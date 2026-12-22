public class ENUM {

    static void main() {

        enum Status {
            PENDING,
            SUCCESS,
            FAILED;

            void print() {
                System.out.println(this);
            }
        }
        ;

        enum Level {
            LOW(1),
            MEDIUM(2),
            HIGH(3);


            private final int value;

            Level(int value) {
                this.value = value;
            }

            public int getValue() {
                return value;
            }


        }

        Status.SUCCESS.print();


    }


}
