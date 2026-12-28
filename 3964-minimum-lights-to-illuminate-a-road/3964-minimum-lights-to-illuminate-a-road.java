class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        // Mark positions illuminated from the left.
        int farthestRight = -1;
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                farthestRight = Math.max(farthestRight, i + lights[i]);
            } else if (i <= farthestRight) {
                lights[i] = -1;
            }
        }

        // Mark positions illuminated from the right.
        int farthestLeft = n;
        for (int i = n - 1; i >= 0; i--) {
            if (lights[i] > 0) {
                farthestLeft = Math.min(farthestLeft, i - lights[i]);
            } else if (i >= farthestLeft) {
                lights[i] = -1;
            }
        }

        // Greedily place additional bulbs.
        // Each new bulb can cover at most 3 positions.
        int additionalBulbs = 0;
        int i = 0;

        while (i < n) {
            if (lights[i] == 0) {
                additionalBulbs++;
                i += 3; // Skip the positions covered by the new bulb.
            } else {
                i++;
            }
        }

        // Restore the modified array (optional).
        for (int j = 0; j < n; j++) {
            if (lights[j] == -1) {
                lights[j] = 0;
            }
        }

        return additionalBulbs;
    }
}