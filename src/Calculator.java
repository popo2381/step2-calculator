import java.util.ArrayList;
import java.util.List;

public class Calculator {
    //결과 컬렉션
    private List<Integer> results=new ArrayList<Integer>();

    public int calculate(int value1, int value2, char operator) {
        int result = 0;
        // if문
        if (operator == '+') {
            result = (value1 + value2); // 덧셈 (+)
        } else if (operator == '-') {
            result = (value1 - value2); // 뺄셈 (-)
        } else if (operator == '*') {
            result = (value1 * value2); // 곱셈 (×)
        } else if (operator == '/') {
            if (value2 == 0) {
                // 산술 예외처리
                throw new ArithmeticException("나눗셈 연산에서 분모에 0이 입력될 수 없습니다.");
            } else {
                result = (value1 / value2); // 나눗셈 (÷)
            }
        } else {
            // 비인가 예외 처리
            throw new IllegalArgumentException("다시 입력하세요.");
        }
        results.add(result); // 결과 값을 컬렉션에 저장
        return result; // 결과 값
    }
    //결과 컬렉션에서 결과 기록 가져오기
    public List<Integer> getResults() {
        return results;
    }
    //선택한 위치의 값을 새롭게 저장할 값으로 수정
    public void setResult(int setValue, int newValue) {
        results.set(setValue-1, newValue);
        this.results = results;
    }
    //가장 오래된 결과 값 삭제
    public void removeResult() {
        if (!results.isEmpty()) {
            int removed = results.remove(0);
            System.out.println("가장 먼저 저장된 결과 " +removed+ "(이)가 삭제되었습니다.");
        } else {
            System.out.println("삭제할 결과가 없습니다.");
        }
    }
}
