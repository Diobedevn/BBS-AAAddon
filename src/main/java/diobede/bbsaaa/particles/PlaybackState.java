package diobede.bbsaaa.particles;

/** Playback bookkeeping independent of Minecraft and native Effekseer handles. */
public final class PlaybackState
{
    public static final int TRIGGER_COUNT = 4;

    private int lastTick = -1;
    private boolean lastRestart;
    private boolean restartRequested;
    private final boolean[] lastTriggers = new boolean[TRIGGER_COUNT];
    private final boolean[] triggersPending = new boolean[TRIGGER_COUNT];
    private long lastFrameNanos;
    private float progress;

    public void observeTick(int tick, boolean restart)
    {
        if (this.lastTick >= 0 && (tick < this.lastTick || (long) tick - this.lastTick > 1))
        {
            this.restartRequested = true;
        }

        if (restart && !this.lastRestart)
        {
            this.restartRequested = true;
        }

        this.lastTick = tick;
        this.lastRestart = restart;
    }

    public boolean consumeRestart()
    {
        boolean requested = this.restartRequested;
        this.restartRequested = false;
        return requested;
    }

    /** A repeatable editor action, independent of the saved restart keyframe. */
    public void requestRestart()
    {
        this.restartRequested = true;
    }

    public void observeTrigger(int index, boolean active)
    {
        if (index < 0 || index >= TRIGGER_COUNT)
        {
            return;
        }

        if (active && !this.lastTriggers[index])
        {
            this.triggersPending[index] = true;
        }

        this.lastTriggers[index] = active;
    }

    /** A repeatable editor action, independent of the saved trigger keyframe. */
    public void requestTrigger(int index)
    {
        if (index >= 0 && index < TRIGGER_COUNT)
        {
            this.triggersPending[index] = true;
        }
    }

    public boolean consumeTrigger(int index)
    {
        if (index < 0 || index >= TRIGGER_COUNT)
        {
            return false;
        }

        boolean pending = this.triggersPending[index];
        this.triggersPending[index] = false;
        return pending;
    }

    public float advance(long nowNanos, float speed, boolean paused)
    {
        if (this.lastFrameNanos != 0 && !paused)
        {
            long elapsed = Math.max(0, nowNanos - this.lastFrameNanos);
            this.progress += elapsed / 1_000_000_000F * 60F * Math.max(0, speed);
        }

        this.lastFrameNanos = paused ? 0 : nowNanos;
        return this.progress;
    }

    /** Restart simulation time without rearming a held restart keyframe. */
    public void resetProgress()
    {
        this.progress = 0;
        this.lastFrameNanos = 0;
    }

    public void reset()
    {
        this.resetProgress();
        this.lastTick = -1;
        this.lastRestart = false;
        this.restartRequested = false;

        for (int i = 0; i < TRIGGER_COUNT; i++)
        {
            this.lastTriggers[i] = false;
            this.triggersPending[i] = false;
        }
    }
}
