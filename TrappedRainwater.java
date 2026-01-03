public class TrappedRainwater {
    public static void main(String args[])
    {
        int barHeight[] = {4,1,6,9,3,10};
        int water = trappedWater(barHeight);

        System.out.println(water);

    }
    public static int trappedWater(int[] barHeight)
    {
        int[] leftMax = new int[barHeight.length];
        int[] rightMax = new int[barHeight.length];
        int n = barHeight.length;

        leftMax[0] = barHeight[0];

        for(int i=1; i<n; i++)
        {
            leftMax[i] = Math.max(barHeight[i], leftMax[i-1]);
        }

        rightMax[n-1] = barHeight[n-1];

        for(int i=n-2; i>=0; i--)
        {
            rightMax[i] = Math.max(barHeight[i], rightMax[i+1]);
        }

        int water = 0;
        
        for(int i=0; i<n; i++)
        {
            int waterLevel = Math.min(leftMax[i], rightMax[i]);
            water += waterLevel - barHeight[i];
        }
        return water;
    }
}
