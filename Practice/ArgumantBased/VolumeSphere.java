class VolumeSphere {
    public static void main(String[] args) {
        System.out.println("Welcome to Determine the volume of a sphere given its radius.");

        if (args.length < 1) {
            System.out.println("Please provide the radius as a command-line argument.");
            return;
        }

        float PI = 3.1415929f;
        float r = Float.parseFloat(args[0]);
        float volume = (4f / 3f) * PI * r * r * r;

        System.out.println("The volume of sphere is " + volume);
    }
}
