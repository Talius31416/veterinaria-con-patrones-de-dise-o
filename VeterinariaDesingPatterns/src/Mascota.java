public class Mascota {
    private String name;
    private String age;
    private String race;
    private Mascota(Builder builder) {
        this.age = builder.age;
        this.name = builder.name;
        this.race = builder.race;
    }

    public String getName(){
        return name;
    }
    public String getAge(){
        return age;
    }
    public String getRace(){
        return race;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public void setRace(String race) {
        this.race = race;
    }

    @Override
    public String toString() {
        return "Name: " + name + "\nAge: " + age + "\nRace: " + race;
    }

    public static class Builder {
        private String name;
        private String age;
        private String race;

        public Builder name(String name) {
            this.name = name;
            return this;
        }
        public Builder age(String age) {
            this.age = age;
            return this;
        }
        public Builder race(String race) {
            this.race = race;
            return this;
        }
        public Mascota build() {
            return new Mascota(this);
        }
    }
}
