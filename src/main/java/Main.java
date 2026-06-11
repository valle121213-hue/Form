public class Main {

    public static void main(String[] args) {
        Post post = new Post();
        post.name = "Ян";
        post.patronymic = "Серегеевич";
        post.surname = "Иванов";
        post.passport = "1234N123456";
        post.phone = "+7 (901)-23-456-78";
        post.subscription = true;

        post.birthdate = new FormDate();
        post.birthdate.day = 11;
        post.birthdate.month = 11;
        post.birthdate.year = 1981;

                      // Для визуализации
        System.out.println("Имя: " + post.name);
        System.out.println("Отчество: " + post.patronymic);
        System.out.println("Фамилия:  " + post.surname);
        System.out.println("Паспорт:  " + post.passport);
        System.out.println("Телефон:  " + post.phone);
        System.out.println("Sms-рассылка:  " + post.subscription);
        System.out.println("Дата рождения:  " + post.birthdate.day + "." + post.birthdate.month + "." + post.birthdate.year);


    }
}
