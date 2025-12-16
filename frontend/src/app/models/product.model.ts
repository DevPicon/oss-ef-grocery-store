export interface Product {
  id?: number;
  codigo: string;
  descripcion: string;
  precioCosto: number;
  stock: number;
  tipo: ProductType;
}

export enum ProductType {
  GASEOSAS = 'GASEOSAS',
  LACTEOS = 'LACTEOS',
  CONSERVAS = 'CONSERVAS'
}
