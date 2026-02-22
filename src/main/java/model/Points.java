package model;

public enum Points {
    ZERO,
    FIFTEEN,
    THIRTY,
    FORTY,
    AD;

    public PointResult onWin(Points opponentPoint) {
        return switch (this) {
            case ZERO -> new PointResult(FIFTEEN, false);

            case FIFTEEN -> new PointResult(THIRTY, false);

            case THIRTY -> new PointResult(FORTY, false);

            case FORTY -> {
                if (opponentPoint == FORTY) {
                    yield new PointResult(AD, false);
                } else if (opponentPoint == AD) {
                    yield new PointResult(FORTY, false);
                } else {
                    yield new PointResult(FORTY, true);
                }
            }
            case AD -> new PointResult(AD, true);
        };
    }

    public Points onLose() {
        if (this == AD) {
            return FORTY;
        }
        return this;
    }

    public String getDisplayValue() {
        return switch (this) {
            case ZERO -> "0";
            case FIFTEEN -> "15";
            case THIRTY -> "30";
            case FORTY -> "40";
            case AD -> "AD";
        };
    }
}
