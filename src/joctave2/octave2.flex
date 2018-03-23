/* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *
 Copyright (C) 2008-2013  Marchand Eric <ricoh51@free.fr>
    
 This file is part of JOctave2.

 Freegressi is free software: you can redistribute it and/or modify
 it under the terms of the GNU General Public License as published by
 the Free Software Foundation, either version 3 of the License, or
 (at your option) any later version.

 Freegressi is distributed in the hope that it will be useful,
 but WITHOUT ANY WARRANTY; without even the implied warranty of
 MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 GNU General Public License for more details.

 You should have received a copy of the GNU General Public License
 along with Freegressi.  If not, see <http://www.gnu.org/licenses/>.

 * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * */


/* --------------------------Usercode Section------------------------ */

package joctave2;

import java.util.List;
import javax.swing.text.Style;

%%

/* -----------------Options and Declarations Section----------------- */

%class Lexer
%public

%line
%column

%unicode

%eofclose

%ctorarg List<StyledToken> list
%integer 

%{
  StringBuffer string = new StringBuffer();
  List liste;
  int offset = 0;

  private void add(Style style, String str){
    liste.add(new StyledToken(style, offset, str));
    offset += str.length();
  }


%}

%init{
  liste = list;
%init}

LineTerminator = \r|\n|\r\n

Blanc     = {LineTerminator} | [ \t\f]

/* Les nombres réels */
Cas1    = [0-9]+ \. [0-9]*
Cas2    = \. [0-9]+
Cas3    = [0-9]+
Exposant = [eE] [+-]? [0-9]+
Reel = ({Cas1}|{Cas2}|{Cas3}) {Exposant}?
id = [:jletter:][:jletterdigit:]*

InputCharacter = [^\r\n]
Comment1 = "#" {InputCharacter}* {LineTerminator}
Comment2 = "%" {InputCharacter}* {LineTerminator}
//Comment3 = "#{" {InputCharacter}* ~"}#"
Comment3 = "#{" ~"}#"
Comment4 = "%{" ~"}%"
Comment = {Comment1} | {Comment2} | {Comment3} | {Comment4}

//String = "\"" [^\"] ~"\""
//String = "\"" {^LineTerminator} ~"\""

%state STRING

%%
/* ------------------------Lexical Rules Section---------------------- */


<YYINITIAL> {
  
  "+" { add(JEditorPane.OPERATOR, yytext()); }
  "." { add(JEditorPane.OPERATOR, yytext()); }
  "-" { add(JEditorPane.OPERATOR, yytext()); }
  "*" { add(JEditorPane.OPERATOR, yytext()); }
  "/" { add(JEditorPane.OPERATOR, yytext()); }
  "\\" { add(JEditorPane.OPERATOR, yytext()); }
  "^" { add(JEditorPane.OPERATOR, yytext()); }
  "'" { add(JEditorPane.OPERATOR, yytext()); }
  "<" { add(JEditorPane.OPERATOR, yytext()); }
  "=" { add(JEditorPane.OPERATOR, yytext()); }
  ">" { add(JEditorPane.OPERATOR, yytext()); }
  "!" { add(JEditorPane.OPERATOR, yytext()); }
  "~" { add(JEditorPane.OPERATOR, yytext()); }
  "&" { add(JEditorPane.OPERATOR, yytext()); }
  "|" { add(JEditorPane.OPERATOR, yytext()); }
  ":" { add(JEditorPane.OPERATOR, yytext()); }
  "(" { add(JEditorPane.OPERATOR, yytext()); }
  ")" { add(JEditorPane.OPERATOR, yytext()); }
  "[" { add(JEditorPane.OPERATOR, yytext()); }
  "]" { add(JEditorPane.OPERATOR, yytext()); }
  "," { add(JEditorPane.OPERATOR, yytext()); }
  ";" { add(JEditorPane.OPERATOR, yytext()); }

  "__FILE__" { add(JEditorPane.KEYWORD, yytext()); }
  "__LINE__" { add(JEditorPane.KEYWORD, yytext()); }
  "break" { add(JEditorPane.KEYWORD, yytext()); }
  "case" { add(JEditorPane.KEYWORD, yytext()); }
  "catch" { add(JEditorPane.KEYWORD, yytext()); }
  "classdef" { add(JEditorPane.KEYWORD, yytext()); }
  "continue" { add(JEditorPane.KEYWORD, yytext()); }
  "do" { add(JEditorPane.KEYWORD, yytext()); }
  "else" { add(JEditorPane.KEYWORD, yytext()); }
  "elseif" { add(JEditorPane.KEYWORD, yytext()); }
  "end" { add(JEditorPane.KEYWORD, yytext()); }
  "end_try_catch" { add(JEditorPane.KEYWORD, yytext()); }
  "end_unwind_protect" { add(JEditorPane.KEYWORD, yytext()); }
  "endclassdef" { add(JEditorPane.KEYWORD, yytext()); }
  "endenumeration" { add(JEditorPane.KEYWORD, yytext()); }
  "endevents" { add(JEditorPane.KEYWORD, yytext()); }
  "endfor" { add(JEditorPane.KEYWORD, yytext()); }
  "endfunction" { add(JEditorPane.KEYWORD, yytext()); }
  "endif" { add(JEditorPane.KEYWORD, yytext()); }
  "endmethods" { add(JEditorPane.KEYWORD, yytext()); }
  "endparfor" { add(JEditorPane.KEYWORD, yytext()); }
  "endproperties" { add(JEditorPane.KEYWORD, yytext()); }
  "endswitch" { add(JEditorPane.KEYWORD, yytext()); }
  "endwhile" { add(JEditorPane.KEYWORD, yytext()); }
  "enumeration" { add(JEditorPane.KEYWORD, yytext()); }
  "events" { add(JEditorPane.KEYWORD, yytext()); }
  "for" { add(JEditorPane.KEYWORD, yytext()); }
  "function" { add(JEditorPane.KEYWORD, yytext()); }
  "get" { add(JEditorPane.KEYWORD, yytext()); }
  "global" { add(JEditorPane.KEYWORD, yytext()); }
  "if" { add(JEditorPane.KEYWORD, yytext()); }
  "methods" { add(JEditorPane.KEYWORD, yytext()); }
  "otherwise" { add(JEditorPane.KEYWORD, yytext()); }
  "parfor" { add(JEditorPane.KEYWORD, yytext()); }
  "persistent" { add(JEditorPane.KEYWORD, yytext()); }
  "properties" { add(JEditorPane.KEYWORD, yytext()); }
  "return" { add(JEditorPane.KEYWORD, yytext()); }
  "set" { add(JEditorPane.KEYWORD, yytext()); }
  "static" { add(JEditorPane.KEYWORD, yytext()); }
  "switch" { add(JEditorPane.KEYWORD, yytext()); }
  "try" { add(JEditorPane.KEYWORD, yytext()); }
  "until" { add(JEditorPane.KEYWORD, yytext()); }
  "unwind_protect" { add(JEditorPane.KEYWORD, yytext()); }
  "unwind_protect_cleanup" { add(JEditorPane.KEYWORD, yytext()); }
  "while" { add(JEditorPane.KEYWORD, yytext()); }

  "abs" |
  "accumarray" |
  "accumdim" |
  "acos" |
  "acosd" |
  "acosh" |
  "acot" |
  "acotd" |
  "acoth" |
  "acsc" |
  "acscd" |
  "acsch" |
  "add_input_event_hook" |
  "addlistener" |
  "addpath" |
  "addpref" |
  "addproperty" |
  "addtodate" |
  "airy" |
  "all" |
  "allchild" |
  "allow_noninteger_range_as_index" |
  "amd" |
  "ancestor" |
  "and" |
  "angle" |
  "anova" |
  "any" |
  "arch_fit" |
  "arch_rnd" |
  "arch_test" |
  "area" |
  "arg" |
  "argnames" |
  "argv" |
  "arma_rnd" |
  "arrayfun" |
  "ascii" |
  "asctime" |
  "asec" |
  "asecd" |
  "asech" |
  "asin" |
  "asind" |
  "asinh" |
  "assert" |
  "assignin" |
  "atan" |
  "atan2" |
  "atand" |
  "atanh" |
  "atexit" |
  "autoload" |
  "autoreg_matrix" |
  "autumn" |
  "available_graphics_toolkits" |
  "axes" |
  "axis" |
  "balance" |
  "bar" |
  "barh" |
  "bartlett" |
  "bartlett_test" |
  "base2dec" |
  "beep" |
  "beep_on_error" |
  "besselh" |
  "besseli" |
  "besselj" |
  "besselk" |
  "bessely" |
  "beta" |
  "betacdf" |
  "betainc" |
  "betainv" |
  "betaln" |
  "betapdf" |
  "betarnd" |
  "bicg" |
  "bicgstab" |
  "bicubic" |
  "bin2dec" |
  "binary" |
  "bincoeff" |
  "binocdf" |
  "binoinv" |
  "binopdf" |
  "binornd" |
  "bitand" |
  "bitcmp" |
  "bitget" |
  "bitmax" |
  "bitor" |
  "bitpack" |
  "bitset" |
  "bitshift" |
  "bitunpack" |
  "bitxor" |
  "blackman" |
  "blanks" |
  "blkdiag" |
  "blkmm" |
  "bone" |
  "box" |
  "brighten" |
  "bsxfun" |
  "builtin" |
  "bunzip2" |
  "byte_size" |
  "bzip2" |
  "calendar" |
  "canonicalize_file_name" |
  "cart2pol" |
  "cart2sph" |
  "cast" |
  "cat" |
  "cauchy_cdf" |
  "cauchy_inv" |
  "cauchy_pdf" |
  "cauchy_rnd" |
  "caxis" |
  "cbrt" |
  "ccolamd" |
  "cd" |
  "cd" |
  "ceil" |
  "cell" |
  "cell2mat" |
  "cell2struct" |
  "celldisp" |
  "cellfun" |
  "cellindexmat" |
  "cellslices" |
  "cellstr" |
  "center" |
  "cgs" |
  "char" |
  "chdir" |
  "chdir" |
  "chi2cdf" |
  "chi2inv" |
  "chi2pdf" |
  "chi2rnd" |
  "chisquare_test_homogeneity" |
  "chisquare_test_independence" |
  "chol" |
  "chol2inv" |
  "choldelete" |
  "cholinsert" |
  "cholinv" |
  "cholshift" |
  "cholupdate" |
  "chop" |
  "circshift" |
  "cla" |
  "clabel" |
  "class" |
  "clc" |
  "clear" |
  "clf" |
  "clock" |
  "cloglog" |
  "close" |
  "closereq" |
  "colamd" |
  "colloc" |
  "colon" |
  "colorbar" |
  "colormap" |
  "colperm" |
  "colstyle" |
  "columns" |
  "comet" |
  "comet3" |
  "command_line_path" |
  "common_size" |
  "commutation_matrix" |
  "compan" |
  "compare_versions" |
  "compass" |
  "completion_append_char" |
  "completion_matches" |
  "complex" |
  "computer" |
  "cond" |
  "condest" |
  "confirm_recursive_rmdir" |
  "conj" |
  "contour" |
  "contour3" |
  "contourc" |
  "contourf" |
  "contrast" |
  "conv" |
  "conv2" |
  "convhull" |
  "convhulln" |
  "convn" |
  "cool" |
  "copper" |
  "copyfile" |
  "cor_test" |
  "corr" |
  "cos" |
  "cosd" |
  "cosh" |
  "cot" |
  "cotd" |
  "coth" |
  "cov" |
  "cplxpair" |
  "cputime" |
  "crash_dumps_octave_core" |
  "cross" |
  "csc" |
  "cscd" |
  "csch" |
  "cstrcat" |
  "csvread" |
  "csvwrite" |
  "csymamd" |
  "ctime" |
  "ctranspose" |
  "cummax" |
  "cummin" |
  "cumprod" |
  "cumsum" |
  "cumtrapz" |
  "curl" |
  "cylinder" |
  "daspect" |
  "daspk" |
  "daspk_options" |
  "dasrt" |
  "dasrt_options" |
  "dassl" |
  "dassl_options" |
  "date" |
  "datenum" |
  "datestr" |
  "datetick" |
  "datevec" |
  "dbclear" |
  "dbcont" |
  "dbdown" |
  "dblquad" |
  "dbnext" |
  "dbquit" |
  "dbstack" |
  "dbstatus" |
  "dbstep" |
  "dbstop" |
  "dbtype" |
  "dbup" |
  "dbwhere" |
  "deal" |
  "deblank" |
  "debug_on_error" |
  "debug_on_interrupt" |
  "debug_on_warning" |
  "dec2base" |
  "dec2bin" |
  "dec2hex" |
  "deconv" |
  "default_save_options" |
  "del2" |
  "delaunay" |
  "delaunay3" |
  "delaunayn" |
  "delete" |
  "dellistener" |
  "demo" |
  "det" |
  "detrend" |
  "diag" |
  "diary" |
  "diff" |
  "diffpara" |
  "diffuse" |
  "dims" |
  "dir" |
  "discrete_cdf" |
  "discrete_inv" |
  "discrete_pdf" |
  "discrete_rnd" |
  "disp" |
  "display" |
  "divergence" |
  "dlmread" |
  "dlmwrite" |
  "dmperm" |
  "do_braindead_shortcircuit_evaluation" |
  "do_string_escapes" |
  "doc" |
  "doc_cache_file" |
  "dos" |
  "dot" |
  "double" |
  "drawnow" |
  "dsearch" |
  "dsearchn" |
  "dump_prefs" |
  "dup2" |
  "duplication_matrix" |
  "durbinlevinson" |
  "e" |
  "echo" |
  "echo_executing_commands" |
  "edit" |
  "edit_history" |
  "EDITOR" |
  "eig" |
  "eigs" |
  "elem" |
  "ellipsoid" |
  "empirical_cdf" |
  "empirical_inv" |
  "empirical_pdf" |
  "empirical_rnd" |
  "endgrent" |
  "endpwent" |
  "eomday" |
  "eps" |
  "eq" |
  "erf" |
  "erfc" |
  "erfcx" |
  "erfinv" |
  "errno" |
  "errno_list" |
  "error" |
  "errorbar" |
  "etime" |
  "etree" |
  "etreeplot" |
  "eval" |
  "evalin" |
  "example" |
  "exec" |
  "EXEC_PATH" |
  "exist" |
  "exit" |
  "exp" |
  "expcdf" |
  "expinv" |
  "expm" |
  "expm1" |
  "exppdf" |
  "exprnd" |
  "eye" |
  "ezcontour" |
  "ezcontourf" |
  "ezmesh" |
  "ezmeshc" |
  "ezplot" |
  "ezplot3" |
  "ezpolar" |
  "ezsurf" |
  "ezsurfc" |
  "f_test_regression" |
  "factor" |
  "factorial" |
  "fail" |
  "false" |
  "fcdf" |
  "fclear" |
  "fclose" |
  "fcntl" |
  "fdisp" |
  "feather" |
  "feof" |
  "ferror" |
  "feval" |
  "fflush" |
  "fft" |
  "fft2" |
  "fftconv" |
  "fftfilt" |
  "fftn" |
  "fftshift" |
  "fftw" |
  "fgetl" |
  "fgets" |
  "fieldnames" |
  "figure" |
  "file_in_loadpath" |
  "file_in_path" |
  "fileattrib" |
  "filemarker" |
  "fileparts" |
  "fileread" |
  "filesep" |
  "fill" |
  "filter" |
  "filter2" |
  "find" |
  "find_dir_in_path" |
  "findall" |
  "findobj" |
  "findstr" |
  "finite" |
  "finv" |
  "fix" |
  "fixed_point_format" |
  "flag" |
  "flipdim" |
  "fliplr" |
  "flipud" |
  "floor" |
  "fminbnd" |
  "fminunc" |
  "fmod" |
  "fnmatch" |
  "foo" |
  "fopen" |
  "fork" |
  "format" |
  "formula" |
  "fortran_vec" |
  "fpdf" |
  "fplot" |
  "fprintf" |
  "fputs" |
  "fractdiff" |
  "fread" |
  "freport" |
  "freqz" |
  "freqz_plot" |
  "frewind" |
  "frnd" |
  "fscanf" |
  "fseek" |
  "fskipl" |
  "fsolve" |
  "ftell" |
  "ftp" |
  "full" |
  "fullfile" |
  "func2str" |
  "functions" |
  "fwrite" |
  "fzero" |
  "gamcdf" |
  "gaminv" |
  "gamma" |
  "gammainc" |
  "gammaln" |
  "gampdf" |
  "gamrnd" |
  "gca" |
  "gcbf" |
  "gcbo" |
  "gcd" |
  "gcf" |
  "ge" |
  "gen_doc_cache" |
  "genpath" |
  "genvarname" |
  "geocdf" |
  "geoinv" |
  "geopdf" |
  "geornd" |
  "get" |
  "get_first_help_sentence" |
  "get_help_text" |
  "get_help_text_from_file" |
  "getappdata" |
  "getegid" |
  "getenv" |
  "geteuid" |
  "getfield" |
  "getgid" |
  "getgrent" |
  "getgrgid" |
  "getgrnam" |
  "gethostname" |
  "getpgrp" |
  "getpid" |
  "getppid" |
  "getpref" |
  "getpwent" |
  "getpwnam" |
  "getpwuid" |
  "getrusage" |
  "getuid" |
  "ginput" |
  "givens" |
  "glob" |
  "glpk" |
  "gls" |
  "gmap40" |
  "gmres" |
  "gmtime" |
  "gnuplot_binary" |
  "gplot" |
  "gradient" |
  "graphics_toolkit" |
  "gray" |
  "gray2ind" |
  "grid" |
  "griddata" |
  "griddata3" |
  "griddatan" |
  "gt" |
  "gtext" |
  "gui_mode" |
  "guidata" |
  "guihandles" |
  "gunzip" |
  "gzip" |
  "hadamard" |
  "hamming" |
  "hankel" |
  "hanning" |
  "help" |
  "hess" |
  "hex2dec" |
  "hex2num" |
  "hggroup" |
  "hidden" |
  "hilb" |
  "hist" |
  "histc" |
  "history" |
  "history_control" |
  "history_file" |
  "history_size" |
  "history_timestamp_format_string" |
  "hold" |
  "home" |
  "horzcat" |
  "hot" |
  "hotelling_test" |
  "hotelling_test_2" |
  "housh" |
  "hsv" |
  "hsv2rgb" |
  "hurst" |
  "hygecdf" |
  "hygeinv" |
  "hygepdf" |
  "hygernd" |
  "hypot" |
  "I" |
  "i" |
  "idivide" |
  "ifelse" |
  "ifft" |
  "ifft2" |
  "ifftn" |
  "ifftshift" |
  "ignore_function_time_stamp" |
  "imag" |
  "image" |
  "IMAGE_PATH" |
  "imagesc" |
  "imfinfo" |
  "imread" |
  "imshow" |
  "imwrite" |
  "ind2gray" |
  "ind2rgb" |
  "ind2sub" |
  "index" |
  "Inf" |
  "inf" |
  "inferiorto" |
  "info" |
  "info_file" |
  "info_program" |
  "inline" |
  "inpolygon" |
  "input" |
  "inputname" |
  "int16" |
  "int2str" |
  "int32" |
  "int64" |
  "int8" |
  "interp1" |
  "interp1q" |
  "interp2" |
  "interp3" |
  "interpft" |
  "interpn" |
  "intersect" |
  "intmax" |
  "intmin" |
  "inv" |
  "invhilb" |
  "ipermute" |
  "iqr" |
  "is_absolute_filename" |
  "is_dq_string" |
  "is_function_handle" |
  "is_leap_year" |
  "is_rooted_relative_filename" |
  "is_sq_string" |
  "is_valid_file_id" |
  "isa" |
  "isalnum" |
  "isalpha" |
  "isappdata" |
  "isargout" |
  "isascii" |
  "isbool" |
  "iscell" |
  "iscellstr" |
  "ischar" |
  "iscntrl" |
  "iscolumn" |
  "iscomplex" |
  "isdebugmode" |
  "isdefinite" |
  "isdeployed" |
  "isdigit" |
  "isdir" |
  "isempty" |
  "isequal" |
  "isequalwithequalnans" |
  "isfield" |
  "isfigure" |
  "isfinite" |
  "isfloat" |
  "isglobal" |
  "isgraph" |
  "ishandle" |
  "ishermitian" |
  "ishghandle" |
  "ishold" |
  "isieee" |
  "isindex" |
  "isinf" |
  "isinteger" |
  "iskeyword" |
  "isletter" |
  "islogical" |
  "islower" |
  "ismac" |
  "ismatrix" |
  "ismember" |
  "ismethod" |
  "isna" |
  "isnan" |
  "isnull" |
  "isnumeric" |
  "isobject" |
  "isocolors" |
  "isonormals" |
  "isosurface" |
  "ispc" |
  "ispref" |
  "isprime" |
  "isprint" |
  "isprop" |
  "ispunct" |
  "isreal" |
  "isrow" |
  "isscalar" |
  "issorted" |
  "isspace" |
  "issparse" |
  "issquare" |
  "isstrprop" |
  "isstruct" |
  "issymmetric" |
  "isunix" |
  "isupper" |
  "isvarname" |
  "isvector" |
  "isxdigit" |
  "J" |
  "j" |
  "jet" |
  "kbhit" |
  "kendall" |
  "keyboard" |
  "kill" |
  "kolmogorov_smirnov_cdf" |
  "kolmogorov_smirnov_test" |
  "kolmogorov_smirnov_test_2" |
  "kron" |
  "kruskal_wallis_test" |
  "krylov" |
  "kurtosis" |
  "laplace_cdf" |
  "laplace_inv" |
  "laplace_pdf" |
  "laplace_rnd" |
  "lasterr" |
  "lasterror" |
  "lastwarn" |
  "lcm" |
  "ldivide" |
  "le" |
  "legend" |
  "legendre" |
  "length" |
  "lgamma" |
  "license" |
  "lin2mu" |
  "line" |
  "link" |
  "linkprop" |
  "linspace" |
  "list_in_columns" |
  "list_primes" |
  "load" |
  "loadaudio" |
  "loaded_graphics_toolkits" |
  "loadobj" |
  "localtime" |
  "log" |
  "log10" |
  "log1p" |
  "log2" |
  "logical" |
  "logistic_cdf" |
  "logistic_inv" |
  "logistic_pdf" |
  "logistic_regression" |
  "logistic_rnd" |
  "logit" |
  "loglog" |
  "loglogerr" |
  "logm" |
  "logncdf" |
  "logninv" |
  "lognpdf" |
  "lognrnd" |
  "logspace" |
  "lookfor" |
  "lookup" |
  "lower" |
  "ls" |
  "ls_command" |
  "lsode" |
  "lsode_options" |
  "lsqnonneg" |
  "lstat" |
  "lt" |
  "lu" |
  "luinc" |
  "luupdate" |
  "magic" |
  "mahalanobis" |
  "make_absolute_filename" |
  "makeinfo_program" |
  "manova" |
  "mat2cell" |
  "mat2str" |
  "matlabroot" |
  "matrix_type" |
  "max" |
  "max_recursion_depth" |
  "mcnemar_test" |
  "md5sum" |
  "mean" |
  "meansq" |
  "median" |
  "menu" |
  "merge" |
  "mesh" |
  "meshc" |
  "meshgrid" |
  "meshz" |
  "methods" |
  "mex" |
  "mexext" |
  "mfilename" |
  "mget" |
  "mgorth" |
  "min" |
  "minus" |
  "mislocked" |
  "missing_function_hook" |
  "mkdir" |
  "mkfifo" |
  "mkoctfile" |
  "mkpp" |
  "mkstemp" |
  "mktime" |
  "mldivide" |
  "mlock" |
  "mod" |
  "mode" |
  "moment" |
  "more" |
  "mouse_wheel_zoom" |
  "movefile" |
  "mpoles" |
  "mpower" |
  "mput" |
  "mrdivide" |
  "mtimes" |
  "mu2lin" |
  "munlock" |
  "NA" |
  "namelengthmax" |
  "NaN" |
  "nan" |
  "nargchk" |
  "nargin" |
  "narginchk" |
  "nargout" |
  "nargoutchk" |
  "native_float_format" |
  "nbincdf" |
  "nbininv" |
  "nbinpdf" |
  "nbinrnd" |
  "nchoosek" |
  "ndgrid" |
  "ndims" |
  "ne" |
  "nelem" |
  "newplot" |
  "news" |
  "nextpow2" |
  "nfields" |
  "nnz" |
  "nonzeros" |
  "norm" |
  "normcdf" |
  "normest" |
  "norminv" |
  "normpdf" |
  "normrnd" |
  "not" |
  "now" |
  "nproc" |
  "nth_element" |
  "nthargout" |
  "nthroot" |
  "ntsc2rgb" |
  "null" |
  "num2cell" |
  "num2hex" |
  "num2str" |
  "numel" |
  "nzmax" |
  "ocean" |
  "octave_config_info" |
  "octave_core_file_limit" |
  "octave_core_file_name" |
  "octave_core_file_options" |
  "OCTAVE_HOME" |
  "octave_tmp_file_name" |
  "OCTAVE_VERSION" |
  "ols" |
  "onCleanup" |
  "onenormest" |
  "ones" |
  "operator ()" |
  "optimget" |
  "optimize_subsasgn_calls" |
  "optimset" |
  "or" |
  "orderfields" |
  "orient" |
  "orth" |
  "output_max_field_width" |
  "output_precision" |
  "P_tmpdir" |
  "pack" |
  "page_output_immediately" |
  "page_screen_output" |
  "PAGER" |
  "PAGER_FLAGS" |
  "pareto" |
  "parseparams" |
  "pascal" |
  "patch" |
  "path" |
  "pathdef" |
  "pathsep" |
  "pause" |
  "pbaspect" |
  "pcg" |
  "pchip" |
  "pclose" |
  "pcolor" |
  "pcr" |
  "peaks" |
  "periodogram" |
  "perl" |
  "perms" |
  "permute" |
  "pi" |
  "pie" |
  "pie3" |
  "pink" |
  "pinv" |
  "pipe" |
  "pkg" |
  "pkg" |
  "planerot" |
  "playaudio" |
  "plot" |
  "plot3" |
  "plotmatrix" |
  "plotyy" |
  "plus" |
  "poisscdf" |
  "poissinv" |
  "poisspdf" |
  "poissrnd" |
  "pol2cart" |
  "polar" |
  "poly" |
  "polyaffine" |
  "polyarea" |
  "polyder" |
  "polyfit" |
  "polygcd" |
  "polyint" |
  "polyout" |
  "polyreduce" |
  "polyval" |
  "polyvalm" |
  "popen" |
  "popen2" |
  "postpad" |
  "pow2" |
  "power" |
  "powerset" |
  "ppder" |
  "ppint" |
  "ppjumps" |
  "ppplot" |
  "ppval" |
  "pqpnonneg" |
  "prctile" |
  "prepad" |
  "primes" |
  "print" |
  "print_empty_dimensions" |
  "print_struct_array_contents" |
  "print_usage" |
  "printf" |
  "prism" |
  "probit" |
  "prod" |
  "profexplore" |
  "profile" |
  "profshow" |
  "program_invocation_name" |
  "program_name" |
  "prop_test_2" |
  "PS1" |
  "PS2" |
  "PS4" |
  "putenv" |
  "puts" |
  "pwd" |
  "python" |
  "qp" |
  "qqplot" |
  "qr" |
  "qrdelete" |
  "qrinsert" |
  "qrshift" |
  "qrupdate" |
  "quad" |
  "quad_options" |
  "quadcc" |
  "quadgk" |
  "quadl" |
  "quadv" |
  "quantile" |
  "quit" |
  "quiver" |
  "quiver3" |
  "qz" |
  "qzhess" |
  "rainbow" |
  "rand" |
  "rande" |
  "randg" |
  "randi" |
  "randn" |
  "randp" |
  "randperm" |
  "range" |
  "rank" |
  "ranks" |
  "rat" |
  "rats" |
  "rcond" |
  "rdivide" |
  "re_read_readline_init_file" |
  "read_readline_init_file" |
  "readdir" |
  "readlink" |
  "real" |
  "reallog" |
  "realmax" |
  "realmin" |
  "realpow" |
  "realsqrt" |
  "record" |
  "rectangle" |
  "rectangle_lw" |
  "rectangle_sw" |
  "rectint" |
  "recycle" |
  "refresh" |
  "refreshdata" |
  "regexp" |
  "regexpi" |
  "regexprep" |
  "regexptranslate" |
  "register_graphics_toolkit" |
  "rehash" |
  "rem" |
  "remove_input_event_hook" |
  "rename" |
  "repelems" |
  "repmat" |
  "reset" |
  "reshape" |
  "residue" |
  "resize" |
  "resize" |
  "restoredefaultpath" |
  "rethrow" |
  "return" |
  "rgb2hsv" |
  "rgb2ind" |
  "rgb2ntsc" |
  "ribbon" |
  "rindex" |
  "rmappdata" |
  "rmdir" |
  "rmfield" |
  "rmpath" |
  "rmpref" |
  "roots" |
  "rose" |
  "rosser" |
  "rot90" |
  "rotdim" |
  "round" |
  "roundb" |
  "rows" |
  "rref" |
  "rsf2csf" |
  "run" |
  "run_count" |
  "run_history" |
  "run_test" |
  "rundemos" |
  "runlength" |
  "runtests" |
  "S_ISBLK" |
  "S_ISCHR" |
  "S_ISDIR" |
  "S_ISFIFO" |
  "S_ISLNK" |
  "S_ISREG" |
  "S_ISSOCK" |
  "save" |
  "save_header_format_string" |
  "save_precision" |
  "saveas" |
  "saveaudio" |
  "saveobj" |
  "savepath" |
  "saving_history" |
  "scanf" |
  "scatter" |
  "scatter3" |
  "schur" |
  "sec" |
  "secd" |
  "sech" |
  "SEEK_CUR" |
  "SEEK_END" |
  "SEEK_SET" |
  "semilogx" |
  "semilogxerr" |
  "semilogy" |
  "semilogyerr" |
  "set" |
  "setappdata" |
  "setaudio" |
  "setdiff" |
  "setenv" |
  "setfield" |
  "setgrent" |
  "setpref" |
  "setpwent" |
  "setxor" |
  "shading" |
  "shg" |
  "shift" |
  "shiftdim" |
  "SIG" |
  "sighup_dumps_octave_core" |
  "sign" |
  "sign_test" |
  "sigterm_dumps_octave_core" |
  "silent_functions" |
  "sin" |
  "sinc" |
  "sind" |
  "sinetone" |
  "sinewave" |
  "single" |
  "sinh" |
  "size" |
  "size_equal" |
  "sizemax" |
  "sizeof" |
  "skewness" |
  "sleep" |
  "slice" |
  "sombrero" |
  "sort" |
  "sortrows" |
  "source" |
  "spalloc" |
  "sparse" |
  "sparse_auto_mutate" |
  "spaugment" |
  "spconvert" |
  "spdiags" |
  "spearman" |
  "spectral_adf" |
  "spectral_xdf" |
  "specular" |
  "speed" |
  "spencer" |
  "speye" |
  "spfun" |
  "sph2cart" |
  "sphere" |
  "spinmap" |
  "spline" |
  "split_long_rows" |
  "spones" |
  "spparms" |
  "sprand" |
  "sprandn" |
  "sprandsym" |
  "sprank" |
  "spring" |
  "sprintf" |
  "spstats" |
  "spy" |
  "sqp" |
  "sqrt" |
  "sqrtm" |
  "squeeze" |
  "sscanf" |
  "stairs" |
  "stat" |
  "statistics" |
  "std" |
  "stderr" |
  "stdin" |
  "stdnormal_cdf" |
  "stdnormal_inv" |
  "stdnormal_pdf" |
  "stdnormal_rnd" |
  "stdout" |
  "stem" |
  "stem3" |
  "stft" |
  "str2double" |
  "str2func" |
  "str2num" |
  "strcat" |
  "strchr" |
  "strcmp" |
  "strcmpi" |
  "strfind" |
  "strftime" |
  "string_fill_char" |
  "strjust" |
  "strmatch" |
  "strncmp" |
  "strncmpi" |
  "strptime" |
  "strread" |
  "strrep" |
  "strsplit" |
  "strtok" |
  "strtrim" |
  "strtrunc" |
  "struct" |
  "struct2cell" |
  "struct_levels_to_print" |
  "structfun" |
  "strvcat" |
  "sub2ind" |
  "subplot" |
  "subsasgn" |
  "subsindex" |
  "subspace" |
  "subsref" |
  "substr" |
  "substruct" |
  "sum" |
  "summer" |
  "sumsq" |
  "superiorto" |
  "suppress_verbose_help_message" |
  "surf" |
  "surface" |
  "surfc" |
  "surfl" |
  "surfnorm" |
  "svd" |
  "svd_driver" |
  "svds" |
  "swapbytes" |
  "syl" |
  "symamd" |
  "symbfact" |
  "symlink" |
  "symrcm" |
  "symvar" |
  "synthesis" |
  "system" |
  "t_test" |
  "t_test_2" |
  "t_test_regression" |
  "table" |
  "tan" |
  "tand" |
  "tanh" |
  "tar" |
  "tcdf" |
  "tempdir" |
  "tempname" |
  "terminal_size" |
  "test" |
  "text" |
  "textread" |
  "textscan" |
  "tic" |
  "tilde_expand" |
  "time" |
  "times" |
  "tinv" |
  "title" |
  "tmpfile" |
  "tmpnam" |
  "toascii" |
  "toc" |
  "toeplitz" |
  "tolower" |
  "toupper" |
  "tpdf" |
  "trace" |
  "transpose" |
  "trapz" |
  "treelayout" |
  "treeplot" |
  "triangle_lw" |
  "triangle_sw" |
  "tril" |
  "trimesh" |
  "triplequad" |
  "triplot" |
  "trisurf" |
  "triu" |
  "trnd" |
  "true" |
  "tsearch" |
  "tsearchn" |
  "type" |
  "typecast" |
  "typeinfo" |
  "u_test" |
  "uigetdir" |
  "uigetfile" |
  "uimenu" |
  "uint16" |
  "uint32" |
  "uint64" |
  "uint8" |
  "uiputfile" |
  "uiresume" |
  "uiwait" |
  "umask" |
  "uminus" |
  "uname" |
  "undo_string_escapes" |
  "unidcdf" |
  "unidinv" |
  "unidpdf" |
  "unidrnd" |
  "unifcdf" |
  "unifinv" |
  "unifpdf" |
  "unifrnd" |
  "union" |
  "unique" |
  "unix" |
  "unlink" |
  "unmkpp" |
  "unpack" |
  "untabify" |
  "untar" |
  "unwrap" |
  "unzip" |
  "uplus" |
  "upper" |
  "urlread" |
  "urlwrite" |
  "usage" |
  "usejava" |
  "usleep" |
  "validatestring" |
  "vander" |
  "var" |
  "var_test" |
  "vec" |
  "vech" |
  "vectorize" |
  "ver" |
  "version" |
  "vertcat" |
  "view" |
  "voronoi" |
  "voronoin" |
  "waitbar" |
  "waitfor" |
  "waitforbuttonpress" |
  "waitpid" |
  "warning" |
  "warranty" |
  "wavread" |
  "wavwrite" |
  "wblcdf" |
  "wblinv" |
  "wblpdf" |
  "wblrnd" |
  "WCONTINUE" |
  "WCOREDUMP" |
  "weekday" |
  "welch_test" |
  "WEXITSTATUS" |
  "what" |
  "which" |
  "white" |
  "whitebg" |
  "who" |
  "whos" |
  "whos_line_format" |
  "wienrnd" |
  "WIFCONTINUED" |
  "WIFEXITED" |
  "WIFSIGNALED" |
  "WIFSTOPPED" |
  "wilcoxon_test" |
  "wilkinson" |
  "winter" |
  "WNOHANG" |
  "WSTOPSIG" |
  "WTERMSIG" |
  "WUNTRACED" |
  "xlabel" |
  "xlim" |
  "xor" |
  "yes_or_no" |
  "ylabel" |
  "ylim" |
  "yulewalker" |
  "z_test" |
  "z_test_2" |
  "zeros" |
  "zip" |
  "zlabel" |
  "zlim" |
  "zscore" { add(JEditorPane.FUNCTIONS, yytext()); }



  {Reel} { add(JEditorPane.NUMBER, yytext()); }
  {id} {  add(JEditorPane.OTHER, yytext());}

  {Comment} {  add(JEditorPane.COMMENT, yytext());}
  \"  { string.setLength(0); string.append(yytext());yybegin(STRING); }
  //{String} {  add(JEditorPane.STRING, yytext());}
  {Blanc} { offset++; }

}

<STRING> {
  \"                             { yybegin(YYINITIAL); 
                                   string.append(yytext());
                                   add(JEditorPane.STRING, string.toString()); }
  [^\n\r\"\\]+                   { string.append( yytext() ); }
  \\t                            { string.append('\t'); }
  \\n                            { string.append('\n'); }

  \\r                            { string.append('\r'); }
  \\\"                           { string.append('\"'); }
  \\                             { string.append('\\'); }
}

[^] { add(JEditorPane.ERRORS, yytext()); 
}
