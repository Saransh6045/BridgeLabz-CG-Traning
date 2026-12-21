package Day_2;
public class RectangleOverlap {
    public static void main(String[] args) {

        // Zone 1 coordinates
        int x1 = 0, y1 = 0;
        int x2 = 5, y2 = 5;

        // Zone 2 coordinates
        int x3 = 3, y3 = 3;
        int x4 = 8, y4 = 8;

        // Calculate overlapping width and height
        int width = Math.min(x2, x4) - Math.max(x1, x3);
        int height = Math.min(y2, y4) - Math.max(y1, y3);

        // Check whether rectangles overlap
        if (width > 0 && height > 0) {

            int area = width * height;

            System.out.println("Zones Overlap: Yes | Overlap Area: "
                    + area + " sq.m.");

        } else {

            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m.");
        }
    }
}

