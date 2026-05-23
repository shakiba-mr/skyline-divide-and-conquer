import java.util.ArrayList;

public class FindSkyline {

    public static ArrayList<SkylinePoint> findSkyline(Building[] buildings) {
        return findSkyline(buildings, 0, buildings.length - 1);
    }

    private static ArrayList<SkylinePoint> findSkyline(Building[] buildings, int left, int right) {
        if (left == right)
            return createSingleBuildingSkyline(buildings[left]);

        int mid = (left + right) / 2;
        ArrayList<SkylinePoint> leftSkyline = findSkyline(buildings, left, mid);
        ArrayList<SkylinePoint> rightSkyline = findSkyline(buildings, mid + 1, right);
        return mergeSkylines(leftSkyline, rightSkyline);
    }

    private static ArrayList<SkylinePoint> createSingleBuildingSkyline(Building building) {
        ArrayList<SkylinePoint> skyline = new ArrayList<>();
        skyline.add(new SkylinePoint(building.getLeft(), building.getHeight()));
        skyline.add(new SkylinePoint(building.getRight(), 0));
        return skyline;
    }

    private static ArrayList<SkylinePoint> mergeSkylines(ArrayList<SkylinePoint> leftSkyline,
                                                         ArrayList<SkylinePoint> rightSkyline) {
        ArrayList<SkylinePoint> result = new ArrayList<>();
        int i = 0, j = 0;
        int leftH = 0, rightH = 0;

        while (i < leftSkyline.size() && j < rightSkyline.size()) {
            SkylinePoint lp = leftSkyline.get(i);
            SkylinePoint rp = rightSkyline.get(j);
            int x;

            if (lp.getX() < rp.getX()) {
                x = lp.getX();
                leftH = lp.getHeight();
                i++;
            } else if (lp.getX() > rp.getX()) {
                x = rp.getX();
                rightH = rp.getHeight();
                j++;
            } else {
                x = lp.getX();
                leftH = lp.getHeight();
                rightH = rp.getHeight();
                i++;
                j++;
            }

            addPoint(result, x, Math.max(leftH, rightH));
        }

        while (i < leftSkyline.size()) {
            SkylinePoint lp = leftSkyline.get(i++);
            addPoint(result, lp.getX(), Math.max(lp.getHeight(), rightH));
        }

        while (j < rightSkyline.size()) {
            SkylinePoint rp = rightSkyline.get(j++);
            addPoint(result, rp.getX(), Math.max(rp.getHeight(), leftH));
        }

        return result;
    }

    private static void addPoint(ArrayList<SkylinePoint> skyline, int x, int height) {
        if (!skyline.isEmpty() && skyline.get(skyline.size() - 1).getHeight() == height)
            return;
        skyline.add(new SkylinePoint(x, height));
    }
}
