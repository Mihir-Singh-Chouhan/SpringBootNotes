````md
# 🔥 Dynamic Bean Injection in Spring Boot (Hinglish Notes)

## 📌 Scenario
Humare paas **same interface (`Payment`) ke multiple implementations** hain  
aur hume **runtime par decide karna hai kaunsa bean use hoga**.

---

## 🧩 Interface
```java
public interface Payment {
    void payment();
}
````

👉 Ye contract hai.
👉 Saare payment types isko implement karenge.

---

## 🧩 Implementations (Beans)

### ✅ RayzorPay

```java
@Component
public class RayzorPay implements Payment {
    public void payment() {
        System.out.println("RayzorPay ::::::: ");
    }
}
```

* Spring bean ban gaya
* Default bean name 👉 **`rayzorPay`**
  (class name ka camelCase)

---

### ⚠ StripePay

```java
@Service
@Component
public class StripePay implements Payment {
    public void payment() {
        System.out.println("StripePay :::::::: ");
    }
}
```

⚠ **Important Note**

* `@Service` bhi `@Component` hi hota hai
* Dono likhna ❌ **galat / unnecessary**
* Sirf ek use karo 👇

✅ Correct:

```java
@Service
public class StripePay implements Payment { }
```

Bean name 👉 **`stripePay`**

---

## 🧩 ApplicationContext Injection

```java
@SpringBootApplication
public class AuthApplication implements CommandLineRunner {

    private final ApplicationContext context;

    public AuthApplication(ApplicationContext context) {
        this.context = context;
    }

    @Override
    public void run(String... args) {
        Payment pay = context.getBean("rayzorPay", Payment.class);
        pay.payment();
    }
}
```

### 🔑 Samajhne wali baat

* `ApplicationContext` = Spring ka **container**
* Isme saare beans stored hote hain
* `getBean()` se hum **runtime par bean nikal sakte hain**

---

## 🧠 Bean Name Rule (VERY IMPORTANT)

Spring default bean name:

```text
ClassName → camelCase
```

| Class       | Bean Name   |
| ----------- | ----------- |
| `RayzorPay` | `rayzorPay` |
| `StripePay` | `stripePay` |

❌ `rayzorPay` ≠ `razorPay`
Spelling exact honi chahiye

---

## 🧪 Dynamic Injection Example

```java
Payment stripePay = context.getBean("stripePay", Payment.class);
stripePay.payment();
```

OR

```java
Payment rayzorPay = context.getBean("rayzorPay", Payment.class);
rayzorPay.payment();
```

👉 Runtime par decide ho raha hai kaunsa payment use karna hai

---

## 🚫 Common Mistakes

❌ `import context;`
✔ `import org.springframework.context.ApplicationContext;`

❌ Bean name galat spelling
✔ Exact camelCase use karo

❌ `@Component` + `@Service` ek saath
✔ Sirf ek annotation

---

## ⭐ Best Practice (Recommended Way)

### Map ke through dynamic selection (NO ApplicationContext)

```java
@Component
public class PaymentService {

    private final Map<String, Payment> payments;

    public PaymentService(Map<String, Payment> payments) {
        this.payments = payments;
    }

    public void pay(String type) {
        payments.get(type).payment();
    }
}
```

Use:

```java
paymentService.pay("rayzorPay");
```

✔ Clean
✔ Testable
✔ Spring-friendly

---

## 🧾 Summary (Yaad Rakhne Layak)

* Same interface ke multiple beans allowed ✅
* Bean name = className (camelCase)
* `ApplicationContext.getBean()` se dynamic bean milta hai
* Hard-coded context use karna ❌ (avoid)
* `Map<String, Interface>` injection ✔ BEST

---

💡 **Interview Line:**

> Spring allows dynamic bean resolution using `ApplicationContext` or by injecting a `Map<String, Interface>` for cleaner design.

---

```
```
