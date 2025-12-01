public class ThanhToanEWallet implements IThanhToan {
    @Override
    public double pay(double amount) {
        // ví dụ giảm 5%
        return amount * 0.95;
    }
}
