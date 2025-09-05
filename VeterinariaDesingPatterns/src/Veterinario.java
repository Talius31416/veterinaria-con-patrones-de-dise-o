public class Veterinario {
    private String name;
    private String id;
    private String address;
    private String phone;
    private Veterinario(Builder builder) {
        this.name = builder.name;
        this.id = builder.id;
        this.address = builder.address;
        this.phone = builder.phone;
    }

    public String getName() {
        return name;
    }
    public String getId() {
        return id;
    }
    public String getAddress() {
        return address;
    }
    public String getPhone() {
        return phone;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "Name: " + name + "\nId: " + id + "\nAddress: " + address + "\nPhone: " + phone;
    }

    public static class Builder {
        private String name;
        private String id;
        private String address;
        private String phone;
        public Builder name(String name) {
            this.name = name;
            return this;
        }
        public Builder address(String address) {
            this.address = address;
            return this;
        }
        public Builder id(String id) {
            this.id = id;
            return this;
        }
        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }
        public Veterinario build() {
            return new Veterinario(this);
        }
    }
}
