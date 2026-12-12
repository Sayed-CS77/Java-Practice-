public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        public class Dimension {
            private int feet;
            private int inches;

            public Dimension(int inches) {
                if (inches < 0) {
                    feet = -1;
                    this.inches = -1;
                } else {
                    feet = inches / 12;
                    this.inches = inches % 12;
                }
            }

            public int getFeet() {
                return feet;
            }

            public int getInches() {
                return inches;
            }
        }

    }
}
