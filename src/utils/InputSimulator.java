package utils;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class InputSimulator {
	private static InputStream originalSystemIn;

	public static void setInput(String input) {
		originalSystemIn = System.in;
		System.setIn(new ByteArrayInputStream(input.getBytes()));
	}

	public static void resetInput() {
		System.setIn(originalSystemIn);
	}
}