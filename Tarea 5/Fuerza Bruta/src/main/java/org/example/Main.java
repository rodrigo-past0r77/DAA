public static void main(String[] args) {
    String descripcion = "Descifrar el mensaje oculto por cifrado César, "
            + "descifrando por fuerza bruta.";
    System.out.println(descripcion);
    System.out.println();

    String alphabet = "abcdefghijklmnñopqrstuvwxyz ,.";

    String secreto = "l.ziu,mf .fzmk,wzilwgfqw mfai kwukmsw flw,wfifsif.upamz plilflmf .fik,.isfm k.lwfmufmsfk.isfmsfiñ.psiftmcpkiuifdfmsfkwulwzfiulpuwgfk.isfiamfjpkmnisigfxzw,mñmufmsflm xspmñ.mflmsftixiflmfitmzpkifsi,puigflm lmfsifnzwu,mzifuwz,mflmftmcpkwfoi ,ifmsfkijwflmfowzuw gfxsi tiulwfsif.upnpkikpwuflmfsw fpjmzwitmzpkiuw gfu.m ,zwfkwu,pumu,mfu.mawfdfiu,pñ.wgfxzmlm ,puilwfifkwu,mumzf.uifzieify.pu,igfsifzieifkw tpkigfmufsifk.isf mfn.ulpziufsi flp xmz i fdf mfkwu .tizifsif.uplilh";

    System.out.println("Mensaje cifrado:");
    System.out.println(secreto);
    System.out.println();

    System.out.println("Intentando todos los desplazamientos (fuerza bruta)...");
    System.out.println("Alfabeto usado: \"" + alphabet + "\"");
    System.out.println();

    int n = alphabet.length();
    for (int shift = 0; shift < n; shift++) {
        String intento = decryptWithShift(secreto, shift, alphabet);
        System.out.println("Desplazamiento = " + shift + " -> " + intento);
    }
}
private static String decryptWithShift(String text, int shift, String alphabet) {
    StringBuilder sb = new StringBuilder();
    int n = alphabet.length();

    for (int i = 0; i < text.length(); i++) {
        char c = text.charAt(i);
        int idx = alphabet.indexOf(c);
        if (idx == -1) {
            sb.append(c);
        } else {
            int newIndex = (idx - shift) % n;
            if (newIndex < 0) newIndex += n;
            sb.append(alphabet.charAt(newIndex));
        }
    }
    return sb.toString();
}