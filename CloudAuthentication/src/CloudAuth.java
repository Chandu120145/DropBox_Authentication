import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class CloudAuth {
	private static final String ACCESS_TOKEN = "sl.u.AGEVmSQcodHt--oEZULmpmdCpC3hjMKHBhrOxB8XCE22g-urCrl51bmZAbyLMXdH5-jqph_JAJZC82-nQAc25fO8MZbEHjLERy9XGajjk-dGymBDf7HF6ODi_s2K_Uax0c5rF8KS30xYv8tdklfqkBmPKlqaRlSM6X-cHCJyWOhrIh443mrAyxxRl4W4VZfHJMp_DrT3Y1HxKyhpfBtHmkv5dhAJ1QejR8xrWLXeArvDZCVgM7miBSrTjeM1wrI3q92umMHP5YC9V6amo299HF_2YKu_1WkT5a2GNsoaYXV9SvZdKiQ1p0IVU24Yrs_75bOe6gi-gKTQ5TdCshhVJ-Zd9-nEal_ww2DdUwavp9bG1SPXlhf8U5TGv_Kve_oTgDPGESzJsAY_c7CE7j-liHOQoHT9KxXxDTsbhZcmNzWutbtGRJpWky9ulLAodkFBw1U_Xrl2iaaI8opzpPHZoepuyoqQOsECDz7CTe2rzTIGUruA06qeNTCfnJ09HPrP-AnhjQghQ_L2grJmhPVV3soRoAQJIn8gr3BmvBNXFfi6yxs_bQmTNhb2ZU9TPdh0OXcVrDgZBHy4zbcfAKsKi9hGN0Vetx9n4624-ME7jNaWQjfjjgpU8McFt44Pza30ILWnPSLPnVJ2UvXZyIKiDerzyqkNiYQ6080BreB-qoocngF7EzqNbinC9VVOgwKuAzW3y3wPkp__MTunkwU_rubebwmiRXHlm1on6hAcVM4NdppAPjJndLVhOdPMOuMZzpU-SseQVEXBnxUx_Grhg5pSU0R7ExJCuUXMzzK1dLGyqjRNL6jT-p7TFvQJA97PKZHJ445CO6-_QQXlfdyeWPm2SDhBqFqrAS8x8tmuGv3zjGfAHxPOSlIrmgCCm3m4hRmurhUHpDNyXJAdIAXKH1RjgSrETakkuLuMACP2humIi-pZdrQBKvry2CWEK4KJ-SQ3NPARdAZpKvtdJDQPYVbvIEgUp8lpCrjuAr9gxq9a3QugzkeZWm-cvlQfBRCAoo2WlrDBcX6FE2hgApjAwGzDRpqJI3h-_AqWeJ0bJHPgev98IvWqEXvdNUDNtGblRYAyW5nOolPUpAPAwKbMXi67GZnaLj2ka_UHTRilw_T0xQ";

	public static void main(String[] args) {
		HttpURLConnection connection = null;
		BufferedReader reader = null;

		try {

			String endpoint = "https://api.dropboxapi.com/2/team/members/list_v2";
			URL url = new URL(endpoint);
			connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Authorization", "Bearer " + ACCESS_TOKEN);
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setDoOutput(true);

			String jsonBody = "{\r\n"
					+ "  \"limit\": 1\r\n"
					+ "}";
			try (OutputStream os = connection.getOutputStream()) {
				byte[] input = jsonBody.getBytes("utf-8");
				os.write(input, 0, input.length);
			}

			int responseCode = connection.getResponseCode();
			System.out.println("Response Code: " + responseCode);

			if (responseCode == HttpURLConnection.HTTP_OK) {
				reader = new BufferedReader(new InputStreamReader(connection.getInputStream(), "utf-8"));
				StringBuilder response = new StringBuilder();
				String line;

				while ((line = reader.readLine()) != null) {
					response.append(line.trim());
				}

				System.out.println("\n=== Team Information ===");
				System.out.println(response.toString());
			} else {
				reader = new BufferedReader(new InputStreamReader(connection.getErrorStream(), "utf-8"));
				StringBuilder errorResponse = new StringBuilder();
				String line;

				while ((line = reader.readLine()) != null) {
					errorResponse.append(line.trim());
				}

				System.out.println("\nError Response: " + errorResponse.toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (reader != null)
					reader.close();
				if (connection != null)
					connection.disconnect();
			} catch (Exception ex) {
				ex.printStackTrace();
			}
		}
	}
}
